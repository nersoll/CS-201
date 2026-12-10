class PeopleRecord{
    private String name;
    private String surname;
    private String work;
    private String address;
    private String city;
    private String state;
    private String phone;
    private String email;
    private String website;
    //constructor class will starts here
    PeopleRecord(String name, String surname, String work, String address, String city, String state, String phone, String email, String website){
        this.name = name;
        this.surname = surname;
        this.work = work;
        this.address = address;
        this.city = city;
        this.state = state;
        this.phone = phone;
        this.email = email;
        this.website = website;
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

    //compareTo method will starts here
    public int compareTo(PeopleRecord other){
        int answer = this.name.compareTo(other.name);
        if(answer == 0){
            answer = this.surname.compareTo(other.surname);
        }
        return answer;
    }
}