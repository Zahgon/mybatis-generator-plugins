package com.github.dcendents.mybatis.generator.plugin.client;

import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mybatis.generator.api.GeneratedJavaFile;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.PluginAdapter;
import org.mybatis.generator.api.dom.DefaultJavaFormatter;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.Interface;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import lombok.NoArgsConstructor;

/**
 * Mybatis generator plugin to create a generic interface for all mappers.
 */
@NoArgsConstructor
public class CreateGenericInterfacePlugin extends PluginAdapter {

    public static final String INTERFACE = "interface";

    private String interfaceName;

    private Interface genericInterface;

    private FullyQualifiedJavaType genericModel = new FullyQualifiedJavaType("T");

    private FullyQualifiedJavaType genericExample = new FullyQualifiedJavaType("U");

    private FullyQualifiedJavaType genericId = new FullyQualifiedJavaType("V");

    private FullyQualifiedJavaType genericModelList;

    private FullyQualifiedJavaType longPrimitive;

    private Set<String> methodsAdded;

    private Map<IntrospectedTable, FullyQualifiedJavaType> models;

    private Map<IntrospectedTable, FullyQualifiedJavaType> examples;

    private Map<IntrospectedTable, FullyQualifiedJavaType> ids;

    @Override
    public boolean validate(List<String> warnings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void init() {
        genericModelList = FullyQualifiedJavaType.getNewListInstance();
        genericModelList.addTypeArgument(genericModel);
        longPrimitive = new FullyQualifiedJavaType("long");
        FullyQualifiedJavaType className = new FullyQualifiedJavaType(interfaceName);
        className.addTypeArgument(genericModel);
        className.addTypeArgument(genericExample);
        className.addTypeArgument(genericId);
        genericInterface = new Interface(className);
        genericInterface.setVisibility(JavaVisibility.PUBLIC);
        methodsAdded = new HashSet<>();
        models = new HashMap<>();
        examples = new HashMap<>();
        ids = new HashMap<>();
    }

    @Override
    public List<GeneratedJavaFile> contextGenerateAdditionalJavaFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientGenerated(Interface interfaze, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addGenericMethod(Method method, FullyQualifiedJavaType returnType, FullyQualifiedJavaType... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientCountByExampleMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientCountByExampleMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientCountByExample(Method method, IntrospectedTable introspectedTable) {
        examples.put(introspectedTable, method.getParameters().get(0).getType());
        addGenericMethod(method, longPrimitive, genericExample);
    }

    @Override
    public boolean clientDeleteByExampleMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientDeleteByExampleMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientDeleteByExample(Method method) {
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericExample);
    }

    @Override
    public boolean clientDeleteByPrimaryKeyMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientDeleteByPrimaryKeyMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientDeleteByPrimaryKey(Method method, IntrospectedTable introspectedTable) {
        ids.put(introspectedTable, method.getParameters().get(0).getType());
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericId);
    }

    @Override
    public boolean clientInsertMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientInsertMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientInsert(Method method, IntrospectedTable introspectedTable) {
        models.put(introspectedTable, method.getParameters().get(0).getType());
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericModel);
    }

    @Override
    public boolean clientSelectByExampleWithBLOBsMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientSelectByExampleWithBLOBsMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientSelectByExampleWithBLOBs(Method method) {
        addGenericMethod(method, genericModelList, genericExample);
    }

    @Override
    public boolean clientSelectByExampleWithoutBLOBsMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientSelectByExampleWithoutBLOBsMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientSelectByExampleWithoutBLOBs(Method method) {
        addGenericMethod(method, genericModelList, genericExample);
    }

    @Override
    public boolean clientSelectByPrimaryKeyMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientSelectByPrimaryKeyMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientSelectByPrimaryKey(Method method) {
        addGenericMethod(method, genericModel, genericId);
    }

    @Override
    public boolean clientUpdateByExampleSelectiveMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientUpdateByExampleSelectiveMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientUpdateByExampleSelective(Method method) {
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericModel, genericExample);
    }

    @Override
    public boolean clientUpdateByExampleWithBLOBsMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientUpdateByExampleWithBLOBsMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientUpdateByExampleWithBLOBs(Method method) {
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericModel, genericExample);
    }

    @Override
    public boolean clientUpdateByExampleWithoutBLOBsMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientUpdateByExampleWithoutBLOBsMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientUpdateByExampleWithoutBLOBs(Method method) {
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericModel, genericExample);
    }

    @Override
    public boolean clientUpdateByPrimaryKeySelectiveMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientUpdateByPrimaryKeySelectiveMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientUpdateByPrimaryKeySelective(Method method) {
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericModel);
    }

    @Override
    public boolean clientUpdateByPrimaryKeyWithBLOBsMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientUpdateByPrimaryKeyWithBLOBsMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientUpdateByPrimaryKeyWithBLOBs(Method method) {
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericModel);
    }

    @Override
    public boolean clientUpdateByPrimaryKeyWithoutBLOBsMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientUpdateByPrimaryKeyWithoutBLOBsMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientUpdateByPrimaryKeyWithoutBLOBs(Method method) {
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericModel);
    }

    @Override
    public boolean clientInsertSelectiveMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientInsertSelectiveMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientInsertSelective(Method method) {
        addGenericMethod(method, FullyQualifiedJavaType.getIntInstance(), genericModel);
    }

    @Override
    public boolean clientSelectAllMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientSelectAllMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addClientSelectAll(Method method) {
        addGenericMethod(method, genericModel);
    }
}
