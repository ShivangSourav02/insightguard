# InsightGuard - AI-Powered Content Moderation Service 🛡️

![Java](https://img.shields.io/badge/Java-17-blue) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-green) ![AWS](https://img.shields.io/badge/AWS-Serverless-orange)

A serverless, event-driven microservice to automatically moderate user-generated content. The service analyzes user-submitted content by integrating **Amazon Rekognition** for image safety and **Amazon Comprehend** for toxic text detection.

---

### Core Features

* **Asynchronous Moderation:** Submits content moderation jobs to a resilient SQS queue for background processing.
* **AI-Powered Analysis:** Leverages AWS AI services to accurately detect a wide range of inappropriate content.
* **RESTful API:** Provides a clean, secure API for submitting jobs and retrieving results.
* **Scalable & Resilient:** Built on a serverless, decoupled architecture to handle high throughput and ensure fault tolerance.

### Architecture

The system is designed using an event-driven pattern to decouple the API ingestion layer from the backend processing logic. This ensures the API remains fast and responsive, even under heavy load.
