

def call() {
    stage('Build using Shared Library') {
        steps {
            echo "Running Maven build from Shared Library..."
            sh 'mvn clean package'
        }
    }
}
