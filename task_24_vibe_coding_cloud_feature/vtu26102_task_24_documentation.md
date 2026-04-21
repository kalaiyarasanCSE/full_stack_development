# Task 24: Vibe Coding Cloud Feature - Detailed Documentation
**Aim:** Demonstrate AI-assisted cloud-native development (vibe coding) with deployment on AWS.

## Vibe Coding Prompts Used

### Prompt 1: Generate Lambda Handler
```
You are a Java developer. Write an AWS Lambda handler that reads all items
from a DynamoDB table named 'vtu-students' and returns them as JSON.
Use AWS SDK v2. Include error handling.
```

### Prompt 2: Generate Analytics Logic
```
Write a Java method that takes a list of student objects (with fields: name, branch, semester, marks)
and returns: average marks per branch, top performer per branch, and pass/fail ratio.
Return as a Map<String, Object>.
```

### Prompt 3: Generate CloudFormation
```
Generate an AWS SAM template for a serverless app with:
- DynamoDB table for students
- Two Lambda functions (GET /students and GET /analytics)
- API Gateway
- Proper IAM policies
```

## Deployment Steps
```bash
# Install AWS SAM CLI
pip install aws-sam-cli

# Build
sam build

# Deploy
sam deploy --guided

# Test
curl https://<api-id>.execute-api.us-east-1.amazonaws.com/Prod/students
```

## Key Learnings
- Vibe coding accelerates boilerplate generation
- Developer still owns architecture decisions
- AI-generated code needs review for security and edge cases
- Cloud-native = serverless + managed services + auto-scaling
