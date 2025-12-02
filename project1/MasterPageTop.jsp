<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>MG-Blog</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous"> 
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q" crossorigin="anonymous"></script>
<link rel="stylesheet" href="https://code.jquery.com/ui/1.14.1/themes/base/jquery-ui.css">
  <style>
  .ui-autocomplete {
    max-height: 100px;
    overflow-y: auto;
    /* prevent horizontal scrollbar */
    overflow-x: hidden;
  }
  </style>
  <script src="https://code.jquery.com/jquery-3.7.1.js"></script> 
  <!-- jQuery (UI) -->
  <script src="https://code.jquery.com/ui/1.14.1/jquery-ui.js"></script>
  <!-- jQuery Validation Plugin -->
   <script src="https://cdn.jsdelivr.net/npm/jquery-validation@1.19.5/dist/jquery.validate.min.js"></script>


<script src="js/index.js"></script>
</head>
    <body class="d-flex flex-column min-vh-100" style="background-color: #e6f2ff;">
        <nav class="navbar navbar-expand-lg navbar-dark bg-secondary px-5 fixed-top">
            <div class="container-fluid">
            <!-- Brand -->
                <a href="index.jsp" class="navbar-brand fs-4 fw-bold me-auto">MG-Blog</a>

            <!-- Toggle button for mobile view -->
             <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                 <span class="navbar-toggler-icon"></span>
             </button>
                    <ul class="navbar-nav mb-2 mb-lg-0 align-items-center gap-4">
                        <li class="nav-item"><a class="nav-link" aria-current="page" href="dashboard.jsp" id="homePage">Dashborad</a></li>
                        <li class="nav-item"><a class="nav-link active " aria-current="page" href="index.jsp" id="homePage">Home</a></li>
                        <li class="nav-item"><a class="nav-link" href="about.jsp" >About</a></li>
                        <li class="nav-item"><a class="nav-link" href="login.jsp"><button type="button" class="btn btn-outline-primary text-white me-4" id="loginButton">Write Blog</button></a></li>
                    </ul>
            </div>
        </nav>

        <main class="flex-grow-1 pt-5 mt-3" style="overflow: scroll;height: 658px;">
    <div class="container mt-5">