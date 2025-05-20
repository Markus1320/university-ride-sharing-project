import {HttpHeaders} from "@angular/common/http";

export function getAuthenticationHeader(username : string, password : string) : HttpHeaders {
  const credentials = btoa(`${username}:${password}`)
  return new HttpHeaders({
    "Authorization": `Basic ${credentials}`
  });
}
