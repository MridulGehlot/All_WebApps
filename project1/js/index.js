$(()=>{

  let userLoggedIn=false;
    /*
fetch("http://localhost:8080/project1/starter")
  .then(response => response.text())   
  .then(data => {
    console.log('Raw response text:', data);
    try {
      const jsonData = JSON.parse(data);
      console.log('Parsed JSON:', jsonData);
    } catch (error) {
      console.error('JSON parse error:', error);
    }
  })
  .catch(error => {
    console.error('Fetch error:', error);
  });
  */
/*
  fetch("http://localhost:8080/project1/starter")
  .then(response => response.json())
  .then(data => addBlogs(data))
  .catch(error => console.log(error));
  */

        $("#loginForm").validate({
          rules: {
            "username": { required: true },
            "password": { required: true }
          },
          messages: {
            "username": { required: "Please enter your username", },
            "password": { required: "Please enter your password", }
          }
        });

        $("#loginForm").submit(function(event){
          event.preventDefault();
          if($(this).valid()){
            // Perform login request
            fetch("http://localhost:8080/project1/login", {
              method: "POST",
              headers: {
                "Content-Type": "application/x-www-form-urlencoded"
              },
              body: $(this).serialize()
            })
            .then(response => response.json())
            .then(data => {
              console.log("Login successful:", data);
              userLoggedIn=true;
              window.location.href = "dashboard.jsp";
            })
            .catch(error => {
              console.error("Login failed:", error);
            });
          }
        });

  //Register Validation
   $("#RegisterForm").validate({
      rules: {
        "first-name": {
          required: true,
        },
        "last-name": {
          required: true,
        },
        "username": {
          required: true,
        },
        "password": {
          required: true,
        },
        "email": {
          required: true,
          email: true
        }
      },
      messages: {
        "first-name": {
          required: "Please enter your first name",
        },
        "last-name": {
          required: "Please enter your last name",
        },
        "username": {
          required: "Please enter your username",
        },
        "password": {
          required: "Please enter your password",
        },
        "email": {
          required: "Email is required!",
          email: "Enter a valid email address!"
        }
      },
    });
    //Register Request Handling
    $("#RegisterForm").submit(function(event){
      event.preventDefault();
      if($(this).valid()){
        // Perform register request
        fetch("http://localhost:8080/project/register", {
          method: "POST",
          headers: {
            "Content-Type": "application/x-www-form-urlencoded"
          },
          body: $(this).serialize()
        })
        .then(response => response.json())
        .then(data => {
          console.log("Registration successful:", data);
        })
        .catch(error => {
          console.error("Registration failed:", error);
        });
      }
    });


  var tags=["Umesh","Ujjain","Ujwal","Udaipur","Urfi javed","Uford","Umar","Uja","Ulaaj","Uadsad","ussa","usssss"];
for(var i=0;i<tags.length;i++){
  $("#blogs").append(`
    <article class='mb-4' id='${tags[i]}'>
    <h3>${tags[i]}</h3>
    <p>this is content</p>
    </article>
    `);
    function createHandler(id)
    {
    $("#"+id).click(function(){
      //$("#"+id).dialog();
    });
    }
    createHandler(tags[i]);
}
$("#search-topics").autocomplete({
source:tags,
select:function(event,ui){
  console.log(ui.item.label);
  selectElement(ui.item.label);
}
});

});


function selectElement(label){
  $(`#blogs :contains(${label})`).remove();
  $("#blogs").prepend(`
    <article class=mb-4>
    <h3>${label}</h3>
    <p>this is content</p>
    </article>
    `);
}


function addBlogs(data)
{
    $("#blogs").html("");
    data.forEach(blog => {
        $("#blogs").append(`
            <div class="blog">
                <h2>${blog.title}</h2>
                <p>${blog.content}</p>
            </div>
        `);
    });
}