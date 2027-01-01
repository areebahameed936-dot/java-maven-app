def runTest() {
    echo "testing the application..."
    sh 'mvn test'
}

def buildJar() {
    echo "building the application..."
    sh 'mvn package'
}

def buildImage() {
    echo "building the docker image..."
    sh 'docker build -t areebahameed/java-maven-app:2.0 .'
    sh 'docker tag areebahameed/java-maven-app:2.0 10.0.2.15:8007/java-maven-app:2.0'
}

def deployApp() {
    echo 'deploying the application...'
    withCredentials([usernamePassword(credentialsId: 'docker-hub-repo', passwordVariable: 'PASS', usernameVariable: 'USER')]) {
        sh 'echo "$PASS" | docker login -u "$USER" --password-stdin'
        sh 'docker push areebahameed/java-maven-app:2.0'
    }

    withCredentials([usernamePassword(credentialsId: 'nexus-docker-repo', passwordVariable: 'PASS', usernameVariable: 'USER')]) {
        sh 'echo "$PASS" | docker login -u "$USER" --password-stdin 10.0.2.15:8007'
        sh 'docker push 10.0.2.15:8007/java-maven-app:2.0'
    }
}

return this
