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

install(DIRECTORY "include/" DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}")
install(DIRECTORY "config/configMgrSection/" DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}")
install(FILES "config/src/polling/polling_config.h" DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}")

IF(${LIB_TYPE} MATCHES "SHARED")
    INSTALL(TARGETS ${PROJECT_NAME} LIBRARY DESTINATION ${CONFIGMGR_ROOT})
ENDIF(${LIB_TYPE} MATCHES "SHARED")

