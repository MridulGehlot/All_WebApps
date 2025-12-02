<jsp:include page='MasterPageTop.jsp' />

      
<div class="mb-4" id="search-container">
        <label for="search-topics" class="form-label fw-semibold">Search Topics</label>
        <input 
          id="search-topics" 
          type="text" 
          class="form-control" 
          placeholder="Type to search topics...">
      </div>

      <!-- Blogs Section -->
      <section id="blogs">
        <article class="mb-4">
          <h3>Blog Title 1</h3>
          <p>Description for the first blog goes here... Lorem ipsum dolor sit amet consectetur adipisicing elit. Error delectus voluptatem distinctio non dignissimos! Dolorem, doloribus est tempore dignissimos illo quo, eligendi cumque temporibus nemo a laborum dolore quas repellendus!</p>
        </article>
        
        <article class="mb-4">
          <h3>Blog Title 2</h3>
          <p>Description for the second blog goes here... Lorem ipsum dolor sit amet consectetur adipisicing elit. Error delectus voluptatem distinctio non dignissimos! Dolorem, doloribus est tempore dignissimos illo quo, eligendi cumque temporibus nemo a laborum dolore quas repellendus!</p>
        </article>
        <!-- Add more blog articles as needed -->
      </section>

      <jsp:include page='MasterPageBottom.jsp' />