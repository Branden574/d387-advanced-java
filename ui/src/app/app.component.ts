import { Component, OnInit } from '@angular/core';
import {FormControl, FormGroup} from '@angular/forms';
import {HttpClient, HttpResponse,HttpHeaders} from "@angular/common/http";
import { forkJoin, Observable } from 'rxjs';
import {map} from "rxjs/operators";





@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit{
  price: number = 100;
  constructor(private httpClient:HttpClient){}

  // private baseURL:string='http://localhost:8080';
  private baseURL:string='http://localhost:8081';

  private getUrl:string = this.baseURL + '/room/reservation/v1/';
  private postUrl:string = this.baseURL + '/room/reservation/v1';
  public submitted!:boolean;
  roomsearch! : FormGroup;
  rooms! : Room[];
  request!:ReserveRoomRequest;
  currentCheckInVal!:string;
  currentCheckOutVal!:string;
  messages: string[] = [];
  currentIndex = 0;
  currentMessage: string | null = null;
  presentationMessage: string | null = null;
    ngOnInit(){
      this.roomsearch= new FormGroup({
        checkin: new FormControl(''),
        checkout: new FormControl('')
      });

 //     this.rooms=ROOMS;


    const roomsearchValueChanges$ = this.roomsearch.valueChanges;

    // subscribe to the stream
    roomsearchValueChanges$.subscribe(x => {
      console.log('Form value changes:', x);
      this.currentCheckInVal = x.checkin;
      this.currentCheckOutVal = x.checkout;
      if (this.roomsearch.valid && x.checkin && x.checkout) {
        this.onSubmit({value: x, valid: true});
      }
    });

    // Automatically load available rooms for all date ranges on page load
    this.currentCheckInVal = '';
    this.currentCheckOutVal = '';
    this.onSubmit({ value: { checkin: this.currentCheckInVal, checkout: this.currentCheckOutVal }, valid: true });
    this.fetchMessages();
    this.getPresentationMessage().subscribe(message => {
      console.log('Presentation message:', message);
      this.presentationMessage = message;
    });
  }

  fetchMessages() {
    const langs = ['en', 'fr'];
    const requests = langs.map(lang =>
      this.httpClient.get(`${this.baseURL}/api/welcome/message?lang=${lang}`, { responseType: 'text' })
    );

    forkJoin(requests).subscribe(results => {
      this.messages = results;
      if (this.messages.length > 0) {
        this.startMessageCycle();
      }
    });
  }

  startMessageCycle() {
    this.currentMessage = this.messages[this.currentIndex];

    setTimeout(() => {
      this.currentIndex = (this.currentIndex + 1) % this.messages.length;
      this.startMessageCycle(); // Recursively call to keep cycling
    }, 3000);
  }

    onSubmit({value,valid}:{value:Roomsearch,valid:boolean}){
      if (!value.checkin || !value.checkout) {
        // If dates are empty, fetch all rooms without date filters
        this.httpClient.get(this.baseURL + '/room/reservation/v1/all', {responseType: 'json'}).subscribe(
          rooms => {
            console.log('All rooms response:', rooms);
            this.rooms = rooms as Room[];
          }
        );
      } else {
        this.getAll().subscribe(
          response => {
            console.log('Paged rooms response:', response);
            this.rooms = response.content as Room[];
          }
        );
      }
    }
    reserveRoom(value:string){
      this.request = new ReserveRoomRequest(value, this.currentCheckInVal, this.currentCheckOutVal);
      console.log('Creating reservation request:', this.request);

      this.createReservation(this.request).subscribe(() => {
        this.onSubmit({value: {checkin: this.currentCheckInVal, checkout: this.currentCheckOutVal}, valid: true});
      });
    }
    createReservation(body:ReserveRoomRequest) {
      let bodyString = JSON.stringify(body); // Stringify payload
      let headers = new Headers({'Content-Type': 'application/json'}); // ... Set content type to JSON
     // let options = new RequestOptions({headers: headers}); // Create a request option

     const options = {
      headers: new HttpHeaders().append('key', 'value'),

    }

      return this.httpClient.post(this.postUrl, body, options);
    }

  /*mapRoom(response:HttpResponse<any>): Room[]{
    return response.body;
  }*/

    getAll(): Observable<any> {


       return this.httpClient.get(this.baseURL + '/room/reservation/v1?checkin='+ this.currentCheckInVal + '&checkout='+this.currentCheckOutVal, {responseType: 'json'});
    }

  getPresentationMessage(): Observable<string> {
    return this.httpClient.get(this.baseURL + '/api/welcome/presentation-message', {responseType: 'text'})
      .pipe(
        map(response => {
          // console.log('Presentation message:', response);
          return response;
        })
      );
  }
  }



export interface Roomsearch{
    checkin:string;
    checkout:string;
  }




export interface Room{
  id:string;
  roomNumber:string;
  price:string;
  links:string;

}
export class ReserveRoomRequest {
  roomId:string;
  checkin:string;
  checkout:string;

  constructor(roomId:string,
              checkin:string,
              checkout:string) {

    this.roomId = roomId;
    this.checkin = checkin;
    this.checkout = checkout;
  }
}

/*
var ROOMS: Room[]=[
  {
  "id": "13932123",
  "roomNumber" : "409",
  "price" :"20",
  "links" : ""
},
{
  "id": "139324444",
  "roomNumber" : "509",
  "price" :"30",
  "links" : ""
},
{
  "id": "139324888",
  "roomNumber" : "609",
  "price" :"40",
  "links" : ""
}
] */

