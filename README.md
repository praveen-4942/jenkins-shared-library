# Jenkins Shared Library

A reusable Jenkins Shared Library that modularizes common CI/CD pipeline stages for building Docker images, pushing images to Amazon ECR, deploying applications to Kubernetes, and sending build notifications to Google Chat.

## 📂 Repository Structure

```text
jenkins-shared-library/
└── vars/
    ├── dockerBuild.groovy
    ├── ecrPush.groovy
    ├── k8sDeploy.groovy
    └── sendGchatNotification.groovy
```

## 🚀 Features

- Reusable pipeline functions
- Docker image build automation
- Amazon ECR image push
- Kubernetes deployment automation
- Google Chat build notifications
- Simplified Jenkinsfiles
- Centralized CI/CD logic

## 📜 Available Functions

### dockerBuild()

Builds the Docker image using the Dockerfile and tags it appropriately.

### ecrPush()

Authenticates with Amazon ECR and pushes Docker images to the configured repository.

### k8sDeploy()

Deploys the application to Kubernetes and updates the deployment.

### sendGchatNotification()

Sends build status notifications to Google Chat.

## Usage

Import the shared library in Jenkinsfile:

```groovy
@Library('shared-lib') _

pipeline {
    agent any

    stages {

        stage('Docker Build') {
            steps {
                dockerBuild()
            }
        }

        stage('Push To ECR') {
            steps {
                ecrPush()
            }
        }

        stage('Deploy') {
            steps {
                k8sDeploy()
            }
        }
    }

    post {
        success {
            sendGchatNotification("Build Successful")
        }

        failure {
            sendGchatNotification("Build Failed")
        }
    }
}
```

## Technologies Used

- Jenkins Shared Library
- Groovy
- Docker
- Amazon ECR
- Kubernetes
- Google Chat Webhooks

## Benefits

- Code reusability
- Reduced Jenkinsfile complexity
- Centralized pipeline logic
- Easier maintenance
- Consistent CI/CD workflows

---

⭐ Built for scalable and reusable Jenkins CI/CD pipelines.
