pipeline{
  agent any 
    tools{
      maven 'Maven'
      }
    stages{
      stage('Checkout'){
        steps{
          git branch:'main', url:'https://github.com/yashvisharma741-arch/2023MavenList.git'
          }
          }
       stage('Build'){
         steps{
           sh 'mvn clean package'
           }
           }
       stage('Test'){
          steps{
            sh 'mvn test'
            }
            }
        stage('Run application'){
          steps{
            sh 'mvn exec:java -Dexec.mainClass="com.example.App"'
            }
            }
            }
      post{
        success{
          echo 'Success'
          }
        failure{
          echo 'Failed'
          }
          }
          }
