# Task 22: Cloud Providers Comparison
**Aim:** Compare major cloud providers (AWS, Azure, GCP) across key dimensions.

## Comparison Table

| Feature | AWS | Azure | GCP |
|---------|-----|-------|-----|
| Market Share | ~33% (leader) | ~22% | ~11% |
| Founded | 2006 | 2010 | 2008 |
| Compute | EC2 | Azure VMs | Compute Engine |
| Serverless | Lambda | Azure Functions | Cloud Functions |
| Container | EKS (Kubernetes) | AKS | GKE |
| Object Storage | S3 | Blob Storage | Cloud Storage |
| Managed DB | RDS, DynamoDB | Azure SQL, Cosmos DB | Cloud SQL, Firestore |
| ML/AI | SageMaker | Azure ML | Vertex AI |
| CDN | CloudFront | Azure CDN | Cloud CDN |
| DNS | Route 53 | Azure DNS | Cloud DNS |
| Regions | 32+ | 60+ | 37+ |
| Free Tier | 12 months + always free | 12 months + always free | $300 credit + always free |

## Strengths

### AWS
- Largest ecosystem and marketplace
- Most mature services
- Widest global reach
- Best for enterprises migrating from on-prem

### Azure
- Best integration with Microsoft products (Office 365, Active Directory)
- Strong hybrid cloud support
- Preferred by enterprises using Windows Server

### GCP
- Best-in-class data analytics (BigQuery)
- Superior Kubernetes support (invented K8s)
- Strong ML/AI capabilities (TensorFlow)
- Competitive pricing

## Pricing Model
All three use pay-as-you-go with:
- On-demand pricing
- Reserved instances (1-3 year commitments)
- Spot/preemptible instances (cheapest, interruptible)

## Recommendation for VTU Lab
- **Learning/Free Tier:** GCP ($300 credit) or AWS Free Tier
- **Java/Spring Boot:** AWS Elastic Beanstalk or GCP App Engine
- **Microservices:** GKE (GCP) or EKS (AWS)
