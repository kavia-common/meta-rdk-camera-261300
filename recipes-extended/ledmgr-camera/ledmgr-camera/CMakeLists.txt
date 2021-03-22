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

PROJECT(ledmgrcamera)

SET(LEDMGR_ROOT "lib")
SET(LIB_TYPE "SHARED")
SET(LIB_NAME "ledmgr")
SET(LEDTEST_BIN "ledtest")
SET(LEDMGRMAIN_BIN "ledmgrmain")

IF(NOT DEFINED PROJECT_ROOT)
        GET_FILENAME_COMPONENT(PROJECT_ROOT "." ABSOLUTE)
ENDIF(NOT DEFINED PROJECT_ROOT)

FILE(GLOB SOURCES 
        "${PROJECT_ROOT}/ledmgr.c"
        "${PROJECT_ROOT}/ledmgrlogger.c"
    )

INCLUDE_DIRECTORIES( "." )

ADD_LIBRARY(${LIB_NAME} ${LIB_TYPE} ${SOURCES})
ADD_DEFINITIONS(-DRPI_BUILD)

install(FILES "${PROJECT_ROOT}/ledmgr.h" DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}")
install(FILES "${PROJECT_ROOT}/ledmgrlogger.h" DESTINATION "${CMAKE_INSTALL_INCLUDEDIR}")

IF(${LIB_TYPE} MATCHES "SHARED")
    INSTALL(TARGETS ${LIB_NAME} LIBRARY DESTINATION ${LEDMGR_ROOT})
ENDIF(${LIB_TYPE} MATCHES "SHARED")

FILE(GLOB LEDTEST_SRC
        "${PROJECT_ROOT}/ledtest.c"
    )

FILE(GLOB LEDMGRMAIN_SRC
        "${PROJECT_ROOT}/ledmgrmain.c"
    )

ADD_EXECUTABLE(${LEDTEST_BIN} ${LEDTEST_SRC})
ADD_EXECUTABLE(${LEDMGRMAIN_BIN} ${LEDMGRMAIN_SRC})

INSTALL(TARGETS ${LEDTEST_BIN} RUNTIME DESTINATION bin)
INSTALL(TARGETS ${LEDMGRMAIN_BIN} RUNTIME DESTINATION bin)
