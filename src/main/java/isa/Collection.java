/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package isa;

/**
 *
 * @author saniafarooq
 */


import java.util.ArrayList;

public class Collection 
{
    

    private ArrayList<Item> items;
    private ArrayList<Member> members;


    
    public Collection()
    {
        items = new ArrayList<>();
        members = new ArrayList<>();
    }
    
    public void addBook(String title, String author, Member donator, String language, String isbn)
    {
        if(getItem(title) != null)
        {
            System.out.println("Item is Already Exists");
            return;
        }
        
        Book book = new Book(title, author, donator, language, isbn);
        items.add(book);
        
        if(donator != null)
        {
            donator.addDonation(book);
        }
    }
    
    public void addDVD(String title, String director, Member donator, String language, String[] audioLanguages)
    {
        if (getItem(title) != null)
        {
            System.out.println("Item already exists");
            return;
        }
        DVD dvd = new DVD(title, director, donator, language, audioLanguages);
        items.add(dvd);
        
        if(donator != null)
        {
            donator.addDonation(dvd);
        }
    }
    
    public ArrayList<Item> searchItems(String searchTerm)
    {
        ArrayList<Item> results = new ArrayList<>();
        
        for (Item item : items)
        {
            if(item.getTitle() != null && item.getTitle().toLowerCase().contains(searchTerm.toLowerCase()))
            {
                results.add(item);
            }
        }
        return results;
    }
    
    public Item getItem(String title)
    {
        for(Item item : items)
        {
            if(item.getTitle().equalsIgnoreCase(title))
            {
                return item;
            }
        }
        return null;
    }
    public void removeItem(Item item)
    {
        items.remove(item);
    }
    
    public ArrayList<Item> getItems()
    {
        return items;
    }
    
    public void addMember(Member member)
    {
        members.add(member);
    }
    
    public void removeMember(Member member)
    {
        members.remove(member);
    }
    
    public ArrayList<Member> searchMembers(String searchTerm)
    {
        ArrayList<Member> results = new ArrayList<>();
        
        for(Member member :members)
        {
            if(member.getName() != null && member.getName().toLowerCase().contains(searchTerm.toLowerCase()))
            {
                results.add(member);
            }
        }
        return results;
    }
    
    public ArrayList<Member> getMembers()
    {
        return members;
    }
    
    public Member getMemberByEmail(String email)
    {
        for(Member member : members)
        {
           if(member.getEmail() != null && member.getEmail().equalsIgnoreCase(email))
           {
               return member;
           }
                   
                   
        }
        return null;
    }
    
}
