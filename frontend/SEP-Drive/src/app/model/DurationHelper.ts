export function getDurationString(duration : number) {
  let inMins = duration / 60;
  let inHours =  inMins / 60;
  let inDays = inHours / 24;

  let days = Math.floor(inDays);
  let hours = (inDays - days) * 24;
  let roundedHours = Math.floor(hours);
  let mins = (hours - roundedHours) * 60;
  let roundedMins = Math.floor(mins);
  let seconds = Math.floor((mins - roundedMins) * 60);

  let secondsString = seconds > 0 ? (seconds + "s") : "";
  let daysString = days > 0 ? (days + "d" + (hours > 0 || mins > 0 || seconds > 0 ? ", " : "")) : "";
  let hoursString = roundedHours > 0 ? (roundedHours + "h" + (mins > 0 || seconds > 0 ? ", " : "")) : "";
  let minsString = roundedMins > 0 ? (roundedMins + "min" + (seconds > 0 ? ", " : "")) : "";

  return seconds == 0 && mins == 0 && hours == 0 && days == 0 ? "0" : daysString + hoursString + minsString + secondsString;
}
