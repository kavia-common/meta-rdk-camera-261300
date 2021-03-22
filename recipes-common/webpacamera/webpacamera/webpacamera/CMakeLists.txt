##########################################################################
# If not stated otherwise in this file or this component's LICENSE
# file the following copyright and licenses apply:
#
# Copyright 2019 RDK Management
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
# http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.
##########################################################################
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
