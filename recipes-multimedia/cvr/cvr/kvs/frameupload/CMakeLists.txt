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
PROJECT(cvr_daemon_kvs2)

#ADD_DEFINITIONS(-DRTMSG)

FILE(GLOB_RECURSE SOURCES "./core/cvr_daemon.cpp" "./upload/kvsupload.cpp" )

find_package(PkgConfig REQUIRED)

pkg_check_modules(PKG_gstreamer REQUIRED gstreamer-1.0)
pkg_check_modules(PKG_gstapp REQUIRED gstreamer-app-1.0)

include_directories("./core/" "./upload/")

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

target_include_directories(${PROJECT_NAME} PUBLIC ${PKG_gstreamer_INCLUDE_DIRS} )

TARGET_LINK_LIBRARIES(${PROJECT_NAME} KinesisVideoProducer
                      rtMessage
                      rdkloggers
                      pthread
                      gstreamer-1.0
                      curl
                      configmgr
                      crypto
                      gstapp-1.0
                      log4c
                      RFCConfig
                      glib-2.0
                      gobject-2.0
                      log4cplus
                      plugins
                      sysUtils )

if (ENABLE_CMK_PIPEWIRE)
        TARGET_LINK_LIBRARIES(${PROJECT_NAME}
                pwstream
                )
endif()

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)
