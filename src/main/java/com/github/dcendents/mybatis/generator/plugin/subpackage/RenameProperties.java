package com.github.dcendents.mybatis.generator.plugin.subpackage;

import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.xml.Attribute;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@NoArgsConstructor
@Getter(AccessLevel.PACKAGE)
@Setter(AccessLevel.PACKAGE)
@Slf4j
public class RenameProperties {

    private static final String DOT = ".";

    private boolean enabled;

    private String subPpackage;

    private String classSuffix;

    private String originalType;

    private String newType;

    public void validate(String theSubPpackage, String theClassSuffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String setTypes(String theOriginalType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FullyQualifiedJavaType renameType(FullyQualifiedJavaType theJavaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Attribute renameAttribute(Attribute attribute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void renameAnnotations(List<String> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
