
import { Route, Routes, Navigate } from 'react-router-dom'
import EmployeeTestPage from './pages/EmployeeTestPage'
import LoginPage from './pages/LoginPage'
import ProtectedRoute from './components/ProtectedRoute'
import EmployeePage from './pages/EmployeePage'

function App() {
  
    return (
        <Routes>

             {/* Public route */}
            <Route 
                path='/login'   
                element={<LoginPage />} 
            />
            {/*return <EmployeeTestPage />*/}
            
             {/* Protected route */}
            <Route 
                path='/employees'
                element={
                    <ProtectedRoute>
                        <EmployeePage />
                    </ProtectedRoute>
                }           
            />

            {/* Default route */}
            <Route
                path='/'
                element={<Navigate to="/employees" replace />}
            />

        </Routes>
    )
}

export default App
