#!/bin/bash

message="$1"
if [ -z "$message" ]; then
    echo "Usage: $0 <commit-message>