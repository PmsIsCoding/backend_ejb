package org.cours.backendejb.rest.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation pour spécifier les permissions requises pour accéder à un endpoint
 * L'utilisateur doit avoir au moins une des permissions listées
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequiresPermission {
    /**
     * Liste des permissions requises (OR logique)
     * Si l'utilisateur possède au moins une de ces permissions, l'accès est autorisé
     */
    String[] value() default {};
}
