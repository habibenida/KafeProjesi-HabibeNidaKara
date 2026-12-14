public class SmsAdaptoru implements BildirimGonderici {
    private final String telefonNo;

    public SmsAdaptoru(String telefonNo) {
        if (telefonNo == null || telefonNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Telefon numarasi bos olamaz!");
        }
        this.telefonNo = telefonNo.trim();
    }

    @Override
    public void gonder(String mesaj) {
        System.out.println("[SMS -> " + telefonNo + "]: " + mesaj);
    }
}