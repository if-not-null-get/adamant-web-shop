plugins {
    java
    id("io.spring.dependency-management")
}

dependencies {
    implementation(project(":domain"))
    implementation("org.javamoney:moneta:1.4.4")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.boot:spring-boot-dependencies:3.4.2")
    }
}