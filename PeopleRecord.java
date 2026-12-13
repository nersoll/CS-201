import java.util.Comparator;

class PeopleRecord{
    private String name;
    private String surname;
    private String work;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phone;
    private String email;
    private String website;
    private String birthday;
    private String county;
    private String phone2;


    //left and right child
    PeopleRecord left;
    PeopleRecord right;
    //constructor class will starts here
    PeopleRecord(String name, String surname, String work, String address, String city, String county, String state, String zip, String phone, String phone2, String email, String website, String birthday){
        this.name = name;
        this.surname = surname;
        this.work = work;
        this.address = address;
        this.city = city;
        this.zip = zip;
        this.state = state;
        this.phone = phone;
        this.email = email;
        this.website = website;
        this.birthday = birthday;  
        this.phone2 = phone2;
        this.county = county;
    }   
    class PeopleRecordComparator implements Comparator<PeopleRecord>{
        @Override    
        public int compare(PeopleRecord p1, PeopleRecord p2){
                return p1.compareTo(p2);
            }
    }
    //getters class will starts here 
    public String getName(){
        return name;
    }
    public String getSurname(){
        return surname;
    }
    public String getWork(){
        return work;
    }
    public String getAddress(){
        return address;
    }
    public String getCity(){
        return city;
    }
    public String getState(){
        return state;
    }
    public String getPhone(){
        return phone;
    }
    public String getEmail(){
        return email;
    }
    public String getWebsite(){
        return website;
    }
    public String getCounty(){
    return county;
    }
    public String getZip(){
        return zip;
    }
    public String getPhone2(){
        return phone2;
    }
    public String getBirthday(){
        return birthday;
    }

    //compareTo method will starts here
    public int compareTo(PeopleRecord other){
        int answer = this.name.compareTo(other.name);
        if(answer == 0){
            answer = this.surname.compareTo(other.surname);
        }
        return answer;
    }
}