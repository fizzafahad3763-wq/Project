/*
This Page was coded by Lacie Carey.
 */
package isa;

import java.util.ArrayList;



public class Member {
    
    private String name;
    private String address;
    private String email;
    private int donatedQty;
    private ArrayList<Item> borrowing;
    private ArrayList<Item> donatedItems;
    
    public Member(String name, String address, String email, int donatedQty) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.donatedQty = donatedQty;
        this.borrowing = new ArrayList<>();
        this.donatedItems = new ArrayList<>();
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public String getAddress(){
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public int getDonatedQty() {
        return donatedQty;
    }
    
    public void addDonation(Item item) {
        donatedItems.add(item);
        donatedQty++;
    }

    public ArrayList<Item> getDonatedItems() {
        return donatedItems;
    }

    
    
    public int borrowingQty() {
        return borrowing.size();
    }

    
    public ArrayList<Item> getLoanItems() {
        return new ArrayList<>(borrowing);
    }

    
    public void lend(Item item) {
        
        if (canBorrowMore())
        {
            borrowing.add(item);
        }
        else
        {
            System.out.println("Borrowing Limit Reachedd");
        }
    }

    public void returnItem(Item item) {
        borrowing.remove(item);
    }

    
    //borrowing limit logic.
    
    public boolean canBorrowMore() {
        int max = Math.min(5, donatedQty);
        return borrowing.size() < max;
    }

    
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member other = (Member) o;
        return email != null && email.equalsIgnoreCase(other.email);
    }

    @Override
    public int hashCode() {
        return email == null ? 0 : email.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return name + " <" + email + ">";
    }
}