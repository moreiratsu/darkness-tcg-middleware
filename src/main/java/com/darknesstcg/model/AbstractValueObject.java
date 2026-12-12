package com.darknesstcg.model;

import org.apache.commons.lang3.builder.ToStringBuilder;

/**
 * Clase base para todos los POJOs y DTOs del modelo en Darkness TCG.
 * Proporciona una representación en cadena (toString) automática de los 
 * atributos del objeto mediante la reflexión de Apache Commons Lang.
 */
public abstract class AbstractValueObject {

    public AbstractValueObject() {
    }

    @Override
    public final String toString() {
        return ToStringBuilder.reflectionToString(this);
    }
}