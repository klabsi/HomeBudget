import { createFileRoute } from '@tanstack/react-router'

export const Route = createFileRoute('/hb/login')({
  component: LoginComponent,
})

function LoginComponent() {
  return <form className="container">
      <label htmlFor="uname"><b>Username</b></label>
      <input id="uname" type="text" placeholder="Enter Username" required />

      <label htmlFor="psw"><b>Password</b></label>
      <input id="psw" type="password" placeholder="Enter Password" required />

      <button type="submit">Login</button>

      <label>
        <input type="checkbox" defaultChecked />
        Remember me
      </label>
    </form>
}
