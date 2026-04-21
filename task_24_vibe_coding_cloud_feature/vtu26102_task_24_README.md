# Task 24: Vibe Coding Cloud Feature
**Aim:** Build and deploy a cloud-native feature using AI-assisted (vibe) coding on a cloud platform.

## What is Vibe Coding?
Vibe coding is an AI-assisted development approach where developers describe intent in natural language and AI generates the implementation. The developer guides, reviews, and refines rather than writing every line manually.

## Feature Built: AI-Assisted Student Analytics Dashboard

### Architecture
```
User → API Gateway → Analytics Service → Cloud DB
                   ↓
              AI Summarizer (LLM API)
```

### Cloud Deployment (AWS)
- **Compute:** AWS Lambda (serverless)
- **API:** API Gateway
- **Database:** DynamoDB
- **AI:** AWS Bedrock (Claude)
- **Frontend:** S3 + CloudFront

## Vibe Coding Workflow Used
1. Describe feature: "Create an endpoint that analyzes student performance and returns AI-generated insights"
2. AI generates boilerplate and structure
3. Developer reviews and adjusts business logic
4. AI writes tests
5. Developer deploys to cloud

## Deployment YAML (AWS SAM)
See `vtu26102_task_24_template.yaml`
