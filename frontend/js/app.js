function getUser(){try{return JSON.parse(localStorage.getItem("bookstallUser"));}catch{return null;}}
function showToast(text){const t=document.getElementById("toast");if(!t)return;t.textContent=text;t.style.display="block";setTimeout(()=>t.style.display="none",3000);}
document.addEventListener("DOMContentLoaded", async()=>{
  const user=getUser(), login=document.getElementById("loginNav"), logout=document.getElementById("logoutNav"), my=document.getElementById("myBookingsNav");
  if(user){login?.classList.add("hidden");logout?.classList.remove("hidden");my?.classList.remove("hidden");}
  logout?.addEventListener("click",e=>{e.preventDefault();localStorage.removeItem("bookstallUser");location.reload();});
  document.getElementById("menuToggle")?.addEventListener("click",()=>document.getElementById("mainNav").classList.toggle("open"));
  try{
    const books=await apiRequest("/books");
    const grid=document.getElementById("bookGrid");
    grid.innerHTML=books.map(b=>`<article class="book-card">
      <img class="book-cover" src="${b.imageUrl}" alt="${b.title}">
      <h3>${b.title}</h3><p class="english-title">${b.description}</p>
      <div class="price">₹${Number(b.price).toFixed(2)}</div>
      <button class="gold-button" data-book="${b.id}">Book This Book</button>
    </article>`).join("");
    grid.querySelectorAll("button[data-book]").forEach(btn=>btn.addEventListener("click",()=>bookNow(Number(btn.dataset.book))));
  }catch(err){document.getElementById("bookGrid").innerHTML=`<p class="loading">Could not load books. Start the Spring Boot backend and refresh. (${err.message})</p>`;}
  if(user) loadBookings();
});
async function bookNow(bookId){
  const user=getUser();if(!user){showToast("Please login before booking.");setTimeout(()=>location.href="login.html",900);return;}
  try{await apiRequest("/bookings",{method:"POST",body:JSON.stringify({bookId,userId:user.id,quantity:1})});showToast("Booking successful!");loadBookings();}
  catch(err){showToast(err.message);}
}
async function loadBookings(){
  const user=getUser(), section=document.getElementById("myBookings"), list=document.getElementById("bookingList");
  if(!user||!section||!list)return;
  section.classList.remove("hidden");
  try{
    const bookings=await apiRequest(`/bookings/user/${user.id}`);
    list.innerHTML=bookings.length?bookings.map(b=>`<div class="booking-row"><div><b>${b.bookTitle}</b><small>Booking #${b.id} · ${new Date(b.bookedAt).toLocaleString()}</small></div><strong class="price">₹${Number(b.totalPrice).toFixed(2)}</strong></div>`).join(""):"<p class='loading'>You have no bookings yet.</p>";
  }catch(err){list.innerHTML=`<p>${err.message}</p>`;}
}
