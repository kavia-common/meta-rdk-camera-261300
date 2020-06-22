#/**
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
#**/

cmake_minimum_required(VERSION 1.6.3)

PROJECT(thumbnail)

SET(LIB_TYPE SHARED)

IF(NOT DEFINED PROJECT_ROOT)
        GET_FILENAME_COMPONENT(PROJECT_ROOT "." ABSOLUTE)
ENDIF(NOT DEFINED PROJECT_ROOT)

GET_FILENAME_COMPONENT(THUMBNAIL_ROOT "${PROJECT_ROOT}/smart_thumbnail" ABSOLUTE)
GET_FILENAME_COMPONENT(THUMBNAIL_CVR_LITE_ROOT "${PROJECT_ROOT}/smart_thumbnail_cvr_lite" ABSOLUTE)
GET_FILENAME_COMPONENT(THUMBNAIL_SRC_ROOT "${PROJECT_ROOT}/src" ABSOLUTE)
GET_FILENAME_COMPONENT(NORMAL_THUMBNAIL_ROOT "${PROJECT_ROOT}/normal_thumbnail" ABSOLUTE)

ADD_SUBDIRECTORY(${THUMBNAIL_ROOT} smart_thumbnail)
ADD_SUBDIRECTORY(${THUMBNAIL_CVR_LITE_ROOT} smart_thumbnail_cvr_lite)
ADD_SUBDIRECTORY(${THUMBNAIL_SRC_ROOT} src)
ADD_SUBDIRECTORY(${NORMAL_THUMBNAIL_ROOT} normal_thumbnail)
