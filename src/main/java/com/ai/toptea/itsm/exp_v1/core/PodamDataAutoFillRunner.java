package com.ai.toptea.itsm.exp_v1.core;

import com.ai.toptea.itsm.exp_v1.core.entity.pojo.PodamFillProperties;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import uk.co.jemos.podam.api.PodamFactory;
import uk.co.jemos.podam.api.PodamFactoryImpl;

import java.lang.reflect.Field;
import java.util.List;

@Component
public class PodamDataAutoFillRunner implements CommandLineRunner{

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private PodamFillProperties podamFillProperties;

    private PodamFactory podamFactory = new PodamFactoryImpl();

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        String flag = podamFillProperties.getFlag();
        if (!"true".equals(flag)) {return;}
        System.out.println("[Podam自动填充] 开始自动填充数据...");
        List<PodamFillProperties.TableFill> fillList = podamFillProperties.getValue();
        String entityPackagePrefix = podamFillProperties.getEntityPackagePrefix();
        for (PodamFillProperties.TableFill fill : fillList) {
            String entityName = fill.getName();
            int size = fill.getSize();
            Class<?> entityClass = getEntityClassByName(entityName, entityPackagePrefix);
            if (entityClass == null) {
                System.out.println("[Podam自动填充] 未找到实体类：" + entityName);
                continue;
            }

            // 查询表是否有数据
             long count = ((Number) entityManager.createQuery("SELECT COUNT(e) FROM " + entityName + " e").getSingleResult()).longValue();
            if (count == 0) {
                for (int i = 0; i < size; i++) {
                    Object fake = podamFactory.manufacturePojo(entityClass);
                    Field pkField = entityClass.getDeclaredField("id");
                    pkField.setAccessible(true);
                    pkField.set(fake, null);
                    entityManager.persist(fake);
                }
                entityManager.flush();
                System.out.println("[Podam自动填充] 已自动插入 " + size + " 条假数据到 " + entityName);
            } else {
                System.out.println("[Podam自动填充] " + entityName + " 已有数据，跳过填充");
            }
        }
    }

    private Class<?> getEntityClassByName(String className, String pkg) {
        try {
            // 已经是全限定名/带点的直接加载
            if (className.contains(".")) {
                return Class.forName(className);
            } else if (pkg != null && !pkg.isBlank()) {
                return Class.forName(pkg + "." + className);
            }
        } catch (ClassNotFoundException e) {
            System.err.println("[Podam自动填充] 类加载失败: " + className);
        }
        return null;
    }

}
