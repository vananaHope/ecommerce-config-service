group = "com.ecommerce"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

plugins {
    id("org.springframework.boot") version "3.2.5" // (주: 현시점 최신 안정화 버전)
    id("io.spring.dependency-management") version "1.1.5"
    kotlin("jvm") version "1.9.24"
    kotlin("plugin.spring") version "1.9.24" // 1. 스프링 클래스/함수를 'open'
    kotlin("plugin.jpa") version "1.9.24" // 2. JPA @Entity를 위한 'all-open' (03.02절)
}

// 1. 스프링 클라우드 의존성 버전을 관리하기 위한 BOM(Bill of Materials) 설정
dependencyManagement {
    imports {
        mavenBom("org.springframework.cloud:spring-cloud-dependencies:2023.0.1")
    }
}

dependencies {
    // 1. Config Server 스타터
    implementation("org.springframework.cloud:spring-cloud-config-server")
    // 2. Config Server도 Eureka에 등록하여 고가용성 확보
    implementation("org.springframework.cloud:spring-cloud-starter-netflix-eureka-client")

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(17)
}