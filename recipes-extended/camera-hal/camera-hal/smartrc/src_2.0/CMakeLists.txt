cmake_minimum_required(VERSION 1.6.3)

PROJECT(smartrc)

FILE(GLOB SOURCES
        "smartrc_v2.cpp"
     )

link_directories(${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/ambarella/library/smartrc2/lib/arch_s5l
        ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/data_transfer 
        ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/ambarella/library/preanalysis/lib/arch_s5l )

INCLUDE_DIRECTORIES( ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/prebuild/ambarella/library/smartrc2/include
        ${STAGING_DIR_TARGET}/sdk/fsroot/src/amba/packages/data_transfer/ )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
        smartrc_2_0
        pthread
        rdkloggers
        miscutils
        datatx
        preanalysis_core
        preanalysis
        breakpad_client
        breakpadwrap
        )

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)