import React from 'react'
import PautaForm from './components/PautaForm'
import PautaList from './components/PautaList'
import VotoForm from './components/VotoForm'

export default function App() {
  return (
    <div className="max-w-4xl mx-auto p-6">
      <h1 className="text-3xl font-bold mb-4">CoopVote — Sistema de Votação</h1>
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <div className="bg-white p-4 rounded shadow">
          <PautaForm />
          <PautaList />
        </div>
        <div className="bg-white p-4 rounded shadow">
          <VotoForm />
        </div>
      </div>
    </div>
  )
}
