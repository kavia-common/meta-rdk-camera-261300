cmake_minimum_required(VERSION 1.6.3)

PROJECT(configmgr)

SET(LIB_TYPE SHARED)

SET(CONFIGMGR_ROOT "lib")

FILE(GLOB_RECURSE SOURCES 
        "config/configMgrSection/*.c"
        "config/src/rdkc_config_params.c"
        "config/src/rdkc_mutex_handle.c"
        "config/src/polling/polling_config.c"
     )

INCLUDE_DIRECTORIES(    "include"
                        "config/include"
                        "config/configMgrSection" )

ADD_LIBRARY(${PROJECT_NAME} ${LIB_TYPE} ${SOURCES} )
ADD_DEFINITIONS(-DRPI_BUILD)

install(DIRECTORY "include/" DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}")
install(DIRECTORY "config/configMgrSection/" DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}")
install(FILES "config/src/polling/polling_config.h" DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}")

IF(${LIB_TYPE} MATCHES "SHARED")
    INSTALL(TARGETS ${PROJECT_NAME} LIBRARY DESTINATION ${CONFIGMGR_ROOT})
ENDIF(${LIB_TYPE} MATCHES "SHARED")

