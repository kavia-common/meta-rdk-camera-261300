
cmake_minimum_required(VERSION 1.6.3)

PROJECT(httpclient)

SET(HTTPCLIENT_ROOT "lib")

FILE(GLOB_RECURSE SOURCES 
        "*.cpp"
     )

ADD_LIBRARY(${PROJECT_NAME} ${LIB_TYPE} ${SOURCES} )

install(FILES "HttpClient.h" DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}")

IF(${LIB_TYPE} MATCHES "SHARED")
    TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                curl
                z
                ssl
                crypto
                rdkloggers
                log4c
                )

    INSTALL(TARGETS ${PROJECT_NAME} LIBRARY DESTINATION ${HTTPCLIENT_ROOT})
ENDIF(${LIB_TYPE} MATCHES "SHARED")
