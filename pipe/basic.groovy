pipeline{
    agent any



    stages{
        stage('hello world'){
            steps{
                sh """
                hello world
                """
            }
        }
    }
}