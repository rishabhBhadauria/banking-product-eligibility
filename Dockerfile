FROM amazoncorretto:21
LABEL authors="rishabh"

EXPOSE 8082

ADD ../build/libs/product-eligibility.jar product-eligibility.jar

ENTRYPOINT ["java", "-jar", "product-eligibility.jar"]