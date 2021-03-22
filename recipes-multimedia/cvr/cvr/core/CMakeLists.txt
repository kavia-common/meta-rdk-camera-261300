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
PROJECT(cvr_daemon)

FILE(GLOB_RECURSE SOURCES "${CVR_CORE_ROOT}/cvr_daemon.cpp" )

SET(CVR_ROOT "lib")

find_package(PkgConfig REQUIRED)
pkg_check_modules(PKG_gstreamer1 REQUIRED gstreamer-1.0)

include_directories(${PKG_gstreamer1_INCLUDE_DIRS})
include_directories("../legacy/upload")

ADD_DEFINITIONS(-D_SUPPORT_OBJECT_DETECTION_IV_)

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)
