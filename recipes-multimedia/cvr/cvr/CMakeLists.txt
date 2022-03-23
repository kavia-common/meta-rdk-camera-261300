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

PROJECT(cvr)

SET(LIB_TYPE SHARED)

IF(NOT DEFINED PROJECT_ROOT)
        GET_FILENAME_COMPONENT(PROJECT_ROOT "." ABSOLUTE)
ENDIF(NOT DEFINED PROJECT_ROOT)

GET_FILENAME_COMPONENT(CVR_UPLOAD_ROOT "${PROJECT_ROOT}/legacy/upload" ABSOLUTE)
GET_FILENAME_COMPONENT(CVR_POLLING_ROOT "${PROJECT_ROOT}/polling" ABSOLUTE)
GET_FILENAME_COMPONENT(CVR_CORE_ROOT "${PROJECT_ROOT}/legacy/core" ABSOLUTE)
GET_FILENAME_COMPONENT(CVR_KVS_ROOT "${PROJECT_ROOT}/kvs/clipupload" ABSOLUTE)
GET_FILENAME_COMPONENT(CVR_KVS2_ROOT "${PROJECT_ROOT}/kvs/frameupload" ABSOLUTE)
GET_FILENAME_COMPONENT(CVR_GST_RPI_ROOT "${PROJECT_ROOT}/cvr-gst-rpi" ABSOLUTE)

ADD_SUBDIRECTORY(${CVR_UPLOAD_ROOT} upload)
ADD_SUBDIRECTORY(${CVR_POLLING_ROOT} polling)
ADD_SUBDIRECTORY(${CVR_CORE_ROOT} core)
ADD_SUBDIRECTORY(${CVR_KVS_ROOT} kvs/clipupload)
ADD_SUBDIRECTORY(${CVR_KVS2_ROOT} kvs/frameupload)
ADD_SUBDIRECTORY(${CVR_GST_RPI_ROOT} cvr-gst-rpi)
