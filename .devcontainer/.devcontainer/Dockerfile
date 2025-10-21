# Use a convenient base with curl and basic tools
FROM mcr.microsoft.com/vscode/devcontainers/base:ubuntu-22.04

# Install JDK 17, Maven, sqlite3, git, and other utilities
RUN apt-get update && export DEBIAN_FRONTEND=noninteractive \
  && apt-get install -y --no-install-recommends \
     openjdk-17-jdk \
     maven \
     sqlite3 \
     build-essential \
     wget \
     unzip \
     ca-certificates \
     git \
  && apt-get clean -y && rm -rf /var/lib/apt/lists/*

# Set JAVA_HOME
ENV JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
ENV PATH=$JAVA_HOME/bin:$PATH

# Create workspace folder
RUN mkdir -p /workspace
WORKDIR /workspace

# Create a non-root user 'vscode' is pre-created in devcontainers images; set permissions
