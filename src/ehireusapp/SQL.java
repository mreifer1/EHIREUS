/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ehireusapp;

import java.util.Optional;

/**
 *
 * @author nscardi1
 */
public class SQL {

    public static final String SCHEMA = DatabaseCredentials.USERNAME + "db";
    
    // This is based on the following MySQL documentation pages:
    // https://dev.mysql.com/doc/refman/8.4/en/example-auto-increment.html
    // https://dev.mysql.com/doc/refman/8.4/en/information-functions.html#function_last-insert-id
    public static final String GET_LAST_INSERT_ID = 
            "SELECT LAST_INSERT_ID();";

    public static final String SELECT_ALL_INVOICES
            = "SELECT * FROM " + SCHEMA + ".EHireUSInvoice;";

    public static final String SELECT_ALL_CLIENTS
            = "SELECT * FROM " + SCHEMA + ".EHireUSClient;";

    public static final String SELECT_ALL_PROJECTS
            = "SELECT * FROM " + SCHEMA + ".EHireUSProject;";

    public static final String SELECT_NUMBER_PENDING_INVOICES
            = "SELECT COUNT(*) AS invoiceCount FROM " + SCHEMA + ".EHireUSInvoice "
            + "WHERE Paid=0";

    public static final String SELECT_ALL_EMPLOYEES
            = "SELECT * FROM " + SCHEMA + ".EHireUSEmployee;";
    
    public static final String SELECT_ALL_CONTRACTS =
        "SELECT * FROM " + SCHEMA + ".EHireUSContract;";


    public static final String selectCandidateNameById(long id) {
        return "SELECT FirstName, LastName "
                + "FROM " + SCHEMA + ".EHireUSEmployee "
                + "WHERE E_ID = (" + id + ") "
                + "AND EXISTS(SELECT * FROM "
                + SCHEMA + ".EHireUSCandidate "
                + "WHERE E_ID = " + id + ")";
           
    }
    
    public static final String selectBackOfficeEmployeeNameById(long id) {
        return "SELECT FirstName, LastName "
                + "FROM " + SCHEMA + ".EHireUSEmployee "
                + "WHERE E_ID = (" + id + ") "
                + "AND Status = 'BackOffice'";
    }

    public static final String selectClientCompanyNameById(long id) {
        return "SELECT CompanyName FROM " + SCHEMA + ".EHireUSClient "
                + "WHERE ID=" + id;
    }

//    public static final String selectBackOfficeEmployeeNameById(long id) {
//        return "SELECT FirstName, LastName "
//                + "FROM " + SCHEMA + ".EHireUSEmployee "
//                + "WHERE E_ID = (" + id + ")";
//    }

    
    public static String addNewInvoice(
            String paymentDueDate,
            long candidateId,
            double totalAmount,
            double hoursBilled,
            boolean paid,
            long clientId,
            long employeeId
    ) {
        // https://docs.oracle.com/javase/8/docs/api/java/util/Formatter.html
        return String.format(
                "INSERT INTO %s.EHireUSInvoice"
                + "(PaymentDueDate, CandidateID, TotalAmount, HoursBilled, Paid, ClientID, E_ID)"
                + " VALUES ('%s', %d, %.2f, %.2f, %b, %d, %d)",
                SCHEMA, paymentDueDate, candidateId,
                totalAmount, hoursBilled, paid, clientId,
                employeeId
        );

    }

    public static String addNewProject(long contractId) {
        return String.format(
                "INSERT INTO %s.EHireUSProject (ContractID)"
                + " VALUES (%d)",
                SCHEMA, contractId
        );
    }

    public static String updateProject(long projectId, long contractId) {
        return String.format(
                "UPDATE %s.EHireUSProject "
                + "SET ContractID=%d"
                + " WHERE P_ID=%d",
                SCHEMA, contractId, projectId
        );
    }

    public static String updateInvoice(
            long id,
            String paymentDueDate,
            long candidateId,
            double totalAmount,
            double hoursBilled,
            boolean paid,
            long clientId,
            long employeeId
    ) {
        // https://docs.oracle.com/javase/8/docs/api/java/util/Formatter.html
        return String.format(
                "UPDATE %s.EHireUSInvoice"
                + " SET PaymentDueDate='%s',"
                + " CandidateID=%d,"
                + " TotalAmount=%.2f,"
                + " HoursBilled=%.2f,"
                + " Paid=%b,"
                + " ClientID=%d,"
                + " E_ID=%d"
                + " WHERE I_ID=%d",
                SCHEMA, paymentDueDate, candidateId,
                totalAmount, hoursBilled, paid, clientId,
                employeeId, id
        );
    }

    
    public static String addNewClient(
            String Address,
            String PhoneNumber,
            String Email,
            String BillingAddress,
            String Notes,
            String Status,
            String IndustryType,
            String CompanyName
    ) {

        return String.format(
                "INSERT INTO %s.EHireUSClient "
                + "(Address, PhoneNumber, Email, BillingAddress, Notes, Status, IndustryType, CompanyName) "
                + "VALUES ('%s', '%s', '%s', '%s', '%s', '%s', '%s', '%s')",
                SCHEMA, Address, PhoneNumber, Email, BillingAddress, Notes, Status, IndustryType, CompanyName
        );
    }

    public static String updateClient(
            long id,
            String address,
            String phone,
            String email,
            String billingAddress,
            String notes,
            String status,
            String industryType,
            String companyName
    ) {
        return String.format(
                "UPDATE %s.EHireUSClient SET Address='%s', PhoneNumber='%s', Email='%s', BillingAddress='%s', Notes='%s', Status='%s', IndustryType='%s', CompanyName='%s' WHERE ID=%d",
                SCHEMA, address, phone, email, billingAddress, notes, status, industryType, companyName, id
        );
    }

    
    public static String deleteClient(long id) {
        return String.format(
                "DELETE FROM %s.EHireUSClient WHERE ID = %d",
                SCHEMA, id
        );
    }
    
    
    
    
    public static String addContract(long clientID) {
       return String.format(
           "INSERT INTO %s.EHireUSContract (ClientID) VALUES (%d)",
           SCHEMA, clientID
       );
   }

   public static String updateContract(long c_id, long clientID) {
       return String.format(
           "UPDATE %s.EHireUSContract SET ClientID=%d WHERE C_ID=%d",
           SCHEMA, clientID, c_id
       );
   }

   public static String deleteContract(long c_id) {
       return String.format(
           "DELETE FROM %s.EHireUSContract WHERE C_ID=%d",
           SCHEMA, c_id
       );
   }


    public static String deleteInvoice(long id) {
        return String.format(
                "DELETE FROM %s.EHireUSInvoice WHERE I_ID = %d",
                SCHEMA, id
        );
    }

    public static String deleteProject(long id) {
        return String.format(
                "DELETE FROM %s.EHireUSProject WHERE P_ID = %d",
                SCHEMA, id
        );
    }
    public static final String SELECT_ALL_TIMESHEETS =
             "SELECT "
            + "T_ID, "
            + "DATE_FORMAT(SubmissionDate, '%Y-%m-%d') AS SubmissionDate, "
            + "Status, StartDate, EndDate, ApprovedByName, HoursWorked, ClientID, E_ID "
            + "FROM " + SCHEMA + ".EHireUSTimesheet;";

    public static String selectTimesheetsByClientName(String companyName) {
        return String.format(
                "SELECT t.* FROM %s.EHireUSTimesheet t "
                + "JOIN %s.EHireUSClient c ON t.ClientID = c.ID "
                + "WHERE c.CompanyName = '%s'",
                SCHEMA,
                SCHEMA,
                companyName.replace("'", "''")
        );
    }

    public static String insertTimesheet(
            String startDate,
            String endDate,
            String submissionDate,
            String status,
            String approvedByName,
            double hoursWorked,
            long clientId,
            long employeeId
    ) {
        return String.format(
                "INSERT INTO %s.EHireUSTimesheet "
                + "(StartDate, EndDate, SubmissionDate, Status, ApprovedByName, HoursWorked, ClientID, E_ID) "
                + "VALUES ('%s', '%s', '%s', '%s', '%s', %.2f, %d, %d)",
                SCHEMA,
                startDate,
                endDate,
                submissionDate,
                status,
                approvedByName,
                hoursWorked,
                clientId,
                employeeId
        );
    }

    public static String updateTimesheet(
            long id,
            String startDate,
            String endDate,
            String submissionDate,
            String status,
            String approvedByName,
            double hoursWorked,
            long clientId,
            long employeeId
    ) {
        return String.format(
                "UPDATE %s.EHireUSTimesheet SET "
                + "StartDate='%s', EndDate='%s', SubmissionDate='%s', "
                + "Status='%s', ApprovedByName='%s', HoursWorked=%.2f, "
                + "ClientID=%d, E_ID=%d WHERE T_ID=%d",
                SCHEMA,
                startDate,
                endDate,
                submissionDate,
                status,
                approvedByName,
                hoursWorked,
                clientId,
                employeeId,
                id
        );
    }

    public static String deleteTimesheet(long id) {
        return String.format(
                "DELETE FROM %s.EHireUSTimesheet WHERE T_ID=%d",
                SCHEMA,
                id
        );
    }

    public static String addNewEmployeeToEmployeeTable(
            String Email,
            String Address,
            String FirstName,
            String LastName,
            String Status,
            double PayRate,
            String JobTitle
    ) {

        return String.format(
                "INSERT INTO %s.EHireUSEmployee "
                + "(Email, Address, FirstName, LastName, Status, Payrate, JobTitle) "
                + "VALUES ('%s', '%s', '%s', '%s', '%s', '%s', '%s')",
                SCHEMA, Email, Address, FirstName, LastName, Status, PayRate, JobTitle
        );
    }
    
    public static String addNewCandidate(
            long E_ID,
            Optional<Long> P_ID,
            Optional<Long> ClientID
    ) {
        return "INSERT INTO " + SCHEMA + ".EHireUSCandidate "
                + "VALUES ("
                + E_ID + ", "
                + ((P_ID.isPresent()) ? P_ID.get() : "NULL")
                + ", "
                + ((ClientID.isPresent()) ? ClientID.get() : "NULL")
                + ")";
        
    }

    public static String getEmployeeByID(long id) {
        return String.format("SELECT * FROM %s.EHireUSEmployee WHERE E_ID = %d", SCHEMA, id);
    }

    public static String deleteEmployee(long id) {
        return String.format(
                "DELETE FROM %s.EHireUSEmployee WHERE E_ID = %d",
                SCHEMA, id);
    }
    
    public static String deleteBackOfficeEmployee(long id) {
        return String.format(
                "DELETE FROM %s.EHireUSBackOfficeEmployee WHERE E_ID = %d",
                SCHEMA,
                id);
    }
    
    public static String deleteCandidate(long id) {
        return String.format(
                "DELETE FROM %s.EHireUSCandidate WHERE E_ID = %d",
                SCHEMA, id);
    }
    
    public static String updateCandidate(
            long E_ID, Optional<Long> P_ID, Optional<Long> ClientID) {
        return "UPDATE " + SCHEMA + ".EHireUSCandidate "
                + "SET P_ID=" + (P_ID.isPresent() ? P_ID.get() : "NULL")
                + ", ClientID=" 
                + (ClientID.isPresent() ? ClientID.get() : "NULL")
                + " WHERE E_ID=" + E_ID;
    }
    
    public static String updateEmployee(
            long id,
            String Email,
            String Address,
            String FirstName,
            String LastName,
            String Status,
            double PayRate,
            String JobTitle
    ) {

        return String.format(
                "UPDATE %s.EHireUSEmployee "
                + "SET Email='%s', "
                + "Address='%s', "
                + "FirstName='%s', "
                + "LastName='%s', "
                + "Status='%s', "
                + "PayRate='%s', "
                + "JobTitle='%s' "
                + "WHERE E_ID=%s",
                SCHEMA, Email, Address, FirstName, LastName, Status, PayRate, JobTitle, id);

    }

}
