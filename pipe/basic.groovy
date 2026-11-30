@Library('jenkins-shared-lib@main')
pipeline{


    agent any 
    stages{
        stage("Test"){
            steps {
                script{
                    helloWorld()
                }
            }
        }
    }
}