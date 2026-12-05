package pro.progr.todos

/** Runtime API endpoint supplied by the host application's composition root. */
data class TodosConfig(val apiBaseUrl: String) {
    init {
        require(apiBaseUrl.endsWith('/')) { "apiBaseUrl must end with '/'" }
        require(apiBaseUrl.startsWith("https://")) { "Todos API endpoint must use HTTPS" }
    }
}
