/**
 *
 */
/**
 *
 */
/*
 * module IoCProj1_SetterInjectionTest { requires spring.context; requires
 * spring.beans; }
 */

module IoCProj1_SetterInjectionTest {
    requires spring.context;
    requires spring.beans;
    requires spring.core;

    // This allows Spring to reflectively create beans in this package
    exports com.rgt.sbeans;
}
