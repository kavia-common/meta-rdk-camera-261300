#
# ============================================================================
# RDK MANAGEMENT, LLC CONFIDENTIAL AND PROPRIETARY
# ============================================================================
# This file (and its contents) are the intellectual property of RDK Management, LLC.
# It may not be used, copied, distributed or otherwise  disclosed in whole or in
# part without the express written permission of RDK Management, LLC.
# ============================================================================
# Copyright (c) 2014 RDK Management, LLC. All rights reserved.
# ============================================================================
#

cmake_minimum_required(VERSION 1.6.3)

PROJECT(webpacamera)

#make the list with all the source files
FILE(GLOB SOURCES "webpa-client/src/*.c*"
                   "webpa-client/src/providers/*.c*")

#prepare the include directories
INCLUDE_DIRECTORIES( ${WEBPA_CAMERA_ROOT}/webpa-client/include 
                        ${WEBPA_CAMERA_ROOT}/webpa-client/include/providers/
                        ${WEBPA_CORE_ROOT}/include )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                        configmgr
                        rtMessage 
                        rdkloggers
                        pthread
                        libparodus
                        RFCConfig
                        cjson
                        wrp-c
                        trower-base64
                        wdmp-c
                        dataProvider
			breakpadwrapper
			rfcapi )

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)
