# Guide du projet Pour Ma friend serrar

## Aperçu du monorepo
- `spring-app/` : API Spring Boot (Java 21, Spring Boot 3.5.8). PostgreSQL en production/Docker, H2 pour les tests. Auth simplifiée via en-tete `X-User-Id`.
- `fastapi/` : service Python (FastAPI) avec dependances dans `requirements.txt`.
- Orchestration : `docker-compose.yml` racine (backend + Postgres) et `fastapi/docker-compose.yml` dedie.

## Prerequis
- Docker + Docker Compose
- Java 21 (pour lancer Spring localement)
- Maven 3.9+
- Python 3.11+ (pour FastAPI)
- PowerShell (Windows)

## Lancer l'environnement complet (Docker)
Commandes PowerShell prêtes à copier-coller (depuis la racine `Recrutement_Backend-meed`).
```powershell
docker compose up --build -d backend
docker compose logs -f backend
```
Arrêt et nettoyage :
```powershell
docker compose down
```

## Executer le backend Spring local (hors Docker)
Depuis `spring-app/` :
```powershell
./mvnw spring-boot:run
# ou
mvn spring-boot:run
```
Profil H2 uniquement (optionnel) :
```powershell
mvn spring-boot:run -Dspring.profiles.active=test
```

## Tests backend
```powershell
mvn test
mvn -DskipTests package
```

## FastAPI (aperçu rapide)
```powershell
cd fastapi
python -m venv .venv
.\.venv\Scripts\activate
pip install -r requirements.txt
uvicorn app.main:app --reload
```
Docker FastAPI seul :
```powershell
cd fastapi
docker compose up --build
```

## Flux API principal
1) Inscription recruteur/applicant : `POST /api/auth/register`
2) Creation job (recruteur) : `POST /api/jobs` avec `X-User-Id: <recruiterId>`
3) Candidature (applicant) : `POST /api/applications` avec `X-User-Id: <applicantId>`
4) Planifier entretien (recruteur) : `POST /api/interviews` avec `X-User-Id: <recruiterId>`
5) Statut candidature : `PUT /api/applications/{id}/status` avec `X-User-Id: <recruiterId>`
6) Retirer candidature : `DELETE /api/applications/{id}/withdraw` avec `X-User-Id: <applicantId>`
7) Annuler entretien : `DELETE /api/interviews/{id}` avec `X-User-Id: <recruiterId>`
8) Supprimer job (cascade) : `DELETE /api/jobs/{id}` avec `X-User-Id: <recruiterId>`

## Script smoke test (PowerShell)
Executer les appels un par un (PowerShell, base `http://localhost:8080/api`). Utilise des emails uniques pour eviter les doublons.

### 1) Generer des emails uniques
```powershell
$suffix = Get-Random -Maximum 1000000
$recEmail = "smoke_recruiter_$suffix@example.com"
$appEmail = "smoke_applicant_$suffix@example.com"
```

### 2) Register recruteur
```powershell
$rec = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/auth/register" -ContentType 'application/json' -Body (@{ email=$recEmail; password='Password1!'; firstName='Smoke'; lastName='Recruiter'; role='RECRUITER' } | ConvertTo-Json)
$recruiterId = $rec.user.id
```

### 3) Register applicant
```powershell
$app = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/auth/register" -ContentType 'application/json' -Body (@{ email=$appEmail; password='Password1!'; firstName='Smoke'; lastName='Applicant'; role='APPLICANT' } | ConvertTo-Json)
$applicantId = $app.user.id
```

### 4) Creer un job (recruteur)
```powershell
$job = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/jobs" -ContentType 'application/json' -Headers @{ 'X-User-Id'=$recruiterId } -Body (@{ title='Smoke Job'; description='Full API smoke'; location='Remote'; type='FULL_TIME'; salaryMin=60000; salaryMax=90000; requiredSkills=@('Java','Spring','API') } | ConvertTo-Json -Depth 3)
$jobId = $job.id
```

### 5) Lire un job
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/jobs/$jobId"
```

### 6) Rechercher un job
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/jobs/search?keyword=Smoke"
```

### 7) Lister jobs d'un recruteur
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/jobs/recruiter/$recruiterId"
```

### 8) Mettre a jour un job
```powershell
Invoke-RestMethod -Method Put -Uri "http://localhost:8080/api/jobs/$jobId" -ContentType 'application/json' -Headers @{ 'X-User-Id'=$recruiterId } -Body (@{ title='Smoke Job Updated'; salaryMax=95000; status='OPEN' } | ConvertTo-Json)
```

### 9) Candidature (applicant)
```powershell
$appResp = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/applications" -ContentType 'application/json' -Headers @{ 'X-User-Id'=$applicantId } -Body (@{ jobId=$jobId; coverLetter='Smoke cover'; cvPath='/tmp/smoke.pdf' } | ConvertTo-Json)
$applicationId = $appResp.id
```

### 10) Lire une candidature
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/applications/$applicationId"
```

### 11) Lister candidatures d'un applicant
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/applications/applicant/$applicantId"
```

### 12) Lister candidatures d'un job
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/applications/job/$jobId"
```

### 13) Lister candidatures d'un recruteur
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/applications/recruiter/$recruiterId"
```

### 14) Mettre a jour le statut d'une candidature
```powershell
Invoke-RestMethod -Method Put -Uri "http://localhost:8080/api/applications/$applicationId/status" -ContentType 'application/json' -Headers @{ 'X-User-Id'=$recruiterId } -Body (@{ status='REVIEWED' } | ConvertTo-Json)
```

### 15) Planifier un entretien (recruteur)
```powershell
$scheduledAt = (Get-Date).AddDays(2).ToString('s')
$intResp = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/interviews" -ContentType 'application/json' -Headers @{ 'X-User-Id'=$recruiterId } -Body (@{ applicationId=$applicationId; scheduledAt=$scheduledAt; location='Teams'; meetingLink='https://example.com/teams'; notes='Smoke round' } | ConvertTo-Json)
$interviewId = $intResp.id
```

### 16) Lire un entretien
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/interviews/$interviewId"
```

### 17) Lister entretiens d'un applicant
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/interviews/applicant/$applicantId"
```

### 18) Lister entretiens d'un recruteur
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/interviews/recruiter/$recruiterId"
```

### 19) Mettre a jour un entretien
```powershell
Invoke-RestMethod -Method Put -Uri "http://localhost:8080/api/interviews/$interviewId" -ContentType 'application/json' -Headers @{ 'X-User-Id'=$recruiterId } -Body (@{ status='COMPLETED'; notes='Done' } | ConvertTo-Json)
```

### 20) Retirer une candidature (applicant)
```powershell
Invoke-RestMethod -Method Delete -Uri "http://localhost:8080/api/applications/$applicationId/withdraw" -Headers @{ 'X-User-Id'=$applicantId }
```

### 21) Annuler un entretien (recruteur)
```powershell
Invoke-RestMethod -Method Delete -Uri "http://localhost:8080/api/interviews/$interviewId" -Headers @{ 'X-User-Id'=$recruiterId }
```

### 22) Supprimer un job (cascade)
```powershell
Invoke-RestMethod -Method Delete -Uri "http://localhost:8080/api/jobs/$jobId" -Headers @{ 'X-User-Id'=$recruiterId }
```

## Nettoyage
```powershell
docker compose down -v
```

## Notes
- L'avertissement Docker "version is obsolete" vient de la cle `version` dans docker-compose.yml (sans impact fonctionnel).
- La suppression de job supprime d'abord interviews puis candidatures pour eviter les erreurs de contrainte FK.
