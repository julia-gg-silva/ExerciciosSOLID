
interface EmailNotifier{
    void sendEmail(String to, String subject, String body);
}

interface SmsNofifier{
    void sendSms(String phone, String text);
}

interface PushNotifier{
    void sendPush(String deviceToken, String msg);
}

class EmailOnlyNotifier implements EmailNotifier{
    @Override
    public void sendEmail(String to, String subject, String body) {
        System.out.println("Sending EMAIL to "+ to+ " subject: "+ subject + "Text: "+ body);
    }
}

class SmsOnlyNotifier implements SmsNofifier {
    public void sendSms(String phone, String text) {
        System.out.println("Sending SMS to " + phone + ": " + text);
    }
}

class PushOnlyNotifier implements PushNotifier{
    @Override
    public void sendPush(String deviceToken, String msg) {
        System.out.println("Sending PUSH, your device token is:  "+ deviceToken + " Message: "+ msg);
    }
}

class Main3{
   public static void main(String[] args){
       EmailOnlyNotifier emailOnlyNotifier = new EmailOnlyNotifier();
       SmsOnlyNotifier smsOnlyNotifier = new SmsOnlyNotifier();
       PushOnlyNotifier pushOnlyNotifier = new PushOnlyNotifier();

       emailOnlyNotifier.sendEmail("Julia Garcia", "Prova", "Arquivo de prova");
       smsOnlyNotifier.sendSms("(47)9 99793-1715", "Oiiii");
       pushOnlyNotifier.sendPush("82934829348", "Boa tarde");
   }
}