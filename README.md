# My Spring Boot Application

A brief description of the application.

## Prerequisites

*   Java 17
*   Maven 4.0.0
*   Mysql 8.0.43

## Getting Started 
 1.Clone this repository
 2.Start the application
 3.Created a user seeder class for authentication you can edit details  to fit  your liking 


## Building the application

Run the following command in the root directory:

```bash
./mvnw clean install

```

## Added Authentication inorder for a realistic simulation into a real world application

- **Username**: `tony`
- **Password**: `tony123`

## Endpoints 
*   CREATE ACCOUNT: POST http://localhost:8080/api/accounts
      
        {
        "accountHolderName": "John Doe",
        "balance": 1000
        }
  
*   GET ACCOUNT BY ID: GET http://localhost:8080/api/accounts/{id}

       

*    DEPOSIT : PUT  http://localhost:8080/api/accounts/{id}/deposit

            {
             "amount": 500
            }


*    WITHDRAW : PUT  http://localhost:8080/api/accounts/{id}/withdraw

                {
                "amount": 200
                }

*    GET ALL ACCOUNTS : GET http://localhost:8080/api/accounts/

*    DELETE ACCOUNT : DELETE  http://localhost:8080/api/accounts/{id}

*    TRANSFER FUNDS : PUT  http://localhost:8080/api/accounts/{fromAccountId}/transfer/{toAccountId}

   {
  "amount": 300
}




