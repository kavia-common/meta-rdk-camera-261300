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
cmake_minimum_required(VERSION 2.6)
PROJECT(mp4writer)

#make the list with all the source files
FILE(GLOB_RECURSE SOURCES "${SOURCES_ROOT}/mp4writer/src/*.cpp" )

#prepare the include directories
INCLUDE_DIRECTORIES( ${CMAKE_SOURCE_DIR}/3rdparty/lua-dev
                        ${CMAKE_SOURCE_DIR}/sources/common/include
                        ${CMAKE_SOURCE_DIR}/sources/thelib/include
                        ${CMAKE_SOURCE_DIR}/sources/mp4writer/include )

ADD_EXECUTABLE(${PROJECT_NAME} ${SOURCES})

TARGET_LINK_LIBRARIES(${PROJECT_NAME}
	thelib
	common
	pthread
	tinyxml
	lua-dev
	ssl
	crypto
	dl
)

INSTALL(TARGETS ${PROJECT_NAME} RUNTIME DESTINATION bin)

