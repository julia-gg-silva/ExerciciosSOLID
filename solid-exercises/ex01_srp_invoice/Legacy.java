import java.util.ArrayList;
import java.util.List;

class Invoice {
    private final String id;
    private final String customerEmail;
    private final double total;

    public Invoice(String id, String customerEmail, double total) {
        this.id = id;
        this.customerEmail = customerEmail;
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public double getTotal() {
        return total;
    }
}

class InvoiceCalculator {
    double calculateTotal(java.util.List<Double> items, double tax) {
        double sum = 0;
        for (Double i : items) sum += i;
        return sum * (1 + tax);
    }
}

interface InvoiceRepository {
    void save(Invoice inv);
}

class InvoiceNotifier implements Nofier{
    public void sendEmail(Invoice inv) {
        // Legacy: SMTP inline (pretend)
        System.out.println("Email sent to " + inv.getCustomerEmail());
    }
}

class InvoiceService {

    private final InvoiceCalculator calculator;
    private final InvoiceNotifier notifier;
    private final InvoiceRepository repository;

    public InvoiceService(InvoiceCalculator calculator, InvoiceNotifier notifier, InvoiceRepository repository){

        this.calculator = calculator;
        this.notifier = notifier;
        this.repository = repository;
    }

    public Invoice createInvoice(String id, String customerEmail, java.util.List<Double> items, double tax){
        double total = this.calculator.calculateTotal(items, tax);
        Invoice invoice = new Invoice(id, customerEmail, total);
        repository.save(invoice);
        notifier.sendEmail(invoice);
        return invoice;
    }
}

interface Nofier{
    void sendEmail(Invoice inv);
}

class InMemoryInvoiceRepository implements InvoiceRepository {
    List<Invoice> invoices = new ArrayList<>();

    @Override
    public void save(Invoice invoice) {
        invoices.add(invoice);
        System.out.println("[Mock] Fatura salva em memória: ID=" + invoice.getId() + ", total=" + invoice.getTotal());
    }
}

class MySqlInvoiceRepository implements InvoiceRepository{
    public void save(Invoice inv) {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/app", "user", "pass")) {
            var ps = conn.prepareStatement("INSERT INTO invoice(id,total) VALUES (?,?)");
            ps.setString(1, inv.getId());
            ps.setDouble(2, inv.getTotal());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace(); // legacy: mixes concerns and swallows exceptions
        }
    }
}

