package refactoring;

public class ClinicBillingService {
    private final InsurancePolicy insurancePolicy;
    private final PaymentGateway paymentGateway;
    private final NotificationService notificationService;

    public ClinicBillingService(InsurancePolicy insurancePolicy, PaymentGateway paymentGateway, NotificationService notificationService){
        this.insurancePolicy = insurancePolicy;
        this.paymentGateway = paymentGateway;
        this.notificationService = notificationService;
    }

    public Invoice calculateAndPay( Patient patient, VisitRecord visit){
        if (!patient.isActive()) {
            throw new RuntimeException("Patient record locked");
        }

    }
}