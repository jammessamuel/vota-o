import React, { useState } from 'react'
import api from '../api'

export default function PautaForm() {
  const [titulo, setTitulo] = useState('')
  const [descricao, setDescricao] = useState('')
  const [msg, setMsg] = useState('')

  const handleSubmit = async (e) => {
    e.preventDefault()
    try {
      await api.post('/pautas', { titulo, descricao })
      setMsg('Pauta criada')
      setTitulo('')
      setDescricao('')
      setTimeout(()=>setMsg(''), 2000)
    } catch (err) {
      setMsg('Erro ao criar pauta')
    }
  }

  return (
    <div>
      <h2 className="text-xl font-semibold mb-2">Criar Pauta</h2>
      <form onSubmit={handleSubmit} className="flex flex-col gap-2">
        <input className="border p-2 rounded" placeholder="Título" value={titulo} onChange={e=>setTitulo(e.target.value)} required />
        <input className="border p-2 rounded" placeholder="Descrição" value={descricao} onChange={e=>setDescricao(e.target.value)} />
        <button className="bg-blue-600 text-white p-2 rounded">Criar</button>
      </form>
      {msg && <p className="mt-2 text-sm">{msg}</p>}
    </div>
  )
}
