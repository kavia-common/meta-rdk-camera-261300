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

PROJECT(webpa)

IF(NOT DEFINED PROJECT_ROOT)
        GET_FILENAME_COMPONENT(PROJECT_ROOT "." ABSOLUTE)
ENDIF(NOT DEFINED PROJECT_ROOT)

ADD_DEFINITIONS(-DENABLE_PARODUS)
ADD_DEFINITIONS(-DBREAKPAD)

GET_FILENAME_COMPONENT(WEBPA_CAMERA_ROOT "${PROJECT_ROOT}/webpacamera" ABSOLUTE)
GET_FILENAME_COMPONENT(WEBPA_CORE_ROOT "${PROJECT_ROOT}/webpacore" ABSOLUTE)

ADD_SUBDIRECTORY(${WEBPA_CAMERA_ROOT} webpacamera)

if( NOT DEFINED ENABLE_PARODUS )
ADD_SUBDIRECTORY(${WEBPA_CORE_ROOT} webpacore)
endif()
