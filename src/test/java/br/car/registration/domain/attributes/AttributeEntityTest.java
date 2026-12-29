package br.car.registration.domain.attributes;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.node.NullNode;

import br.car.registration.mappers.PropertyMapper;

class AttributeEntityTest {

    @Test
    void setValue_WhenNull_ShouldClearStoredValues() {
        PropertyDocumentAttribute attribute = new PropertyDocumentAttribute();
        attribute.setValue("2020-01-01");

        attribute.setValue(null);

        assertNull(attribute.getStringValue());
        assertNull(attribute.getIntegerValue());
        assertNull(attribute.getBooleanValue());
        assertNull(attribute.getDateValue());
        assertNull(attribute.getJsonValue());
        assertNull(attribute.getValue());
    }

    @Test
    void getValue_WhenJsonValueIsNullNode_ShouldReturnNull() {
        PropertyDocumentAttribute attribute = new PropertyDocumentAttribute();
        attribute.setJsonValue(NullNode.getInstance());

        assertNull(attribute.getValue());
    }

    @Test
    void toAttributeValue_WhenNullOrNullNode_ShouldReturnNull() {
        assertNull(PropertyMapper.toAttributeValue(null));
        assertNull(PropertyMapper.toAttributeValue(NullNode.getInstance()));
    }
}
